(ns devices.core
  (:require
   [cheshire.core :as json]
   [compojure.coercions :refer [as-uuid]]
   [compojure.core :refer [defroutes DELETE GET PATCH POST]]
   [compojure.middleware :refer [wrap-canonical-redirect]]
   [compojure.route :refer [not-found]]
   [org.httpkit.server :as http.server]
   [ring.middleware.defaults :refer [api-defaults wrap-defaults]]
   [ring.middleware.json :refer [wrap-json-body]]
   [devices.db :as db])
  (:gen-class))


(defroutes handler
  (GET "/health" []
    {:status 200
     :body {:status "ok"}})

  (GET "/devices" [user-id]
    (cond
      (not user-id)
      {:status 400
        :body "User ID must be provided"}

      (not (parse-uuid user-id))
      {:status 400
        :body "Incorrect user ID provided"}

      :else
      (let [scenarios (db/find-by (parse-uuid user-id))]
       {:status 200
        :body scenarios})))

  (POST "/devices" {device-data :body}
    {:status 201
     :body (db/create! device-data)})

  (GET "/devices/:id" [id :<< as-uuid]
    {:status 200
     :body (db/find-by-id id)})

  (PATCH "/devices/:id" [id :<< as-uuid :as {device-data :body}]
    {:status 200
     :body (db/update! id device-data)})

  (DELETE "/devices/:id" [id :<< as-uuid]
    (do
      (db/delete! id)
      {:status 204
       :body "Device deleted"}))

  (POST "/devices/:id/commands" [id :<< as-uuid]
    {:status 200
     :body "Command has been sent"})

  (not-found "There is nothing here."))


(def app
  (-> handler
      (wrap-defaults api-defaults)
      ((fn wrap-json-response [handler]
         (fn [req]
           (-> (handler req)
               (update :body json/generate-string)
               (assoc-in [:headers "Content-Type"] "application/json")))))
      (wrap-canonical-redirect)
      (wrap-json-body {:keywords? true})))


(defn -main [& _args]
  (let [server (http.server/run-server app {:port 8080})]
    (.addShutdownHook
     (Runtime/getRuntime)
     (Thread. server))))




(comment
  ;;
  (defonce server (atom nil))

  (defn stop-server []
    (when-not (nil? @server)
      (@server :timeout 300)
      (reset! server nil)))

  (defn run-server []
    (reset! server (http.server/run-server #'app {:port 8080})))

  (stop-server)

  (run-server)

  ;;
  )
