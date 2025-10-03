(ns temperature-api.core
  (:require
   [clojure.string :as str]
   [cheshire.core :as json]
   [org.httpkit.server :as http.server]
   [compojure.core :refer [defroutes GET]]
   [compojure.route :refer [not-found]]
   [compojure.middleware :refer [wrap-canonical-redirect]]
   [ring.middleware.defaults :refer [wrap-defaults api-defaults]]
   [temperature-api.temperature :refer [temperature-by-location temperature-by-sensor]])
  (:gen-class))


(defroutes handler
  (GET "/health" []
    {:status 200
     :body {:status "ok"}})

  (GET "/temperature" [location]
    (cond
      (or (nil? location)
          (str/blank? location))
      {:status 400
       :body {:error "Location is required"}}

      :else
      {:status 200
       :body (temperature-by-location location)}))

  (GET "/temperature/:sensor-id" [sensor-id]
    {:status 200
     :body (temperature-by-sensor sensor-id)})

  (not-found "There is nothing here."))


(def app
  (-> handler
      (wrap-defaults api-defaults)
      (wrap-canonical-redirect)
      ((fn wrap-json-response [handler]
         (fn [req]
           (-> (handler req)
               (update :body json/generate-string)
               (assoc-in [:headers "Content-Type"] "application/json")))))))


(defn -main [& args]
  (let [server (http.server/run-server #'app {:port 8081})]
    (.addShutdownHook
     (Runtime/getRuntime)
     (Thread. server))))



(comment
  (defonce server (atom nil))

  (defn run-server []
    (reset! server (http.server/run-server #'app {:port 8081})))

  (defn stop-server []
    (@server))

  (run-server)

  (stop-server)

;
  )
