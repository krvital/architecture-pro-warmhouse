(ns temperature-api.temperature
  (:require
   [clojure.string :as str])
  (:import
   (java.time ZonedDateTime)
   (java.time.format DateTimeFormatter)))


(defn rand-temp []
  (+ 18 (rand-int 10)))


(defn sensor->location [sensor]
  (get {"1" "Living Room"
        "2" "Bedroom"
        "3" "Kitchen"}
       sensor
       "Unknown"))


(defn location->sensor [location]
  (-> {"Living Room" "1"
       "Bedroom" "2"
       "Kitchen" "3"}
      (update-keys str/lower-case)
      (get (str/lower-case location) "0")))


(defn instant-time-string []
  (.format (ZonedDateTime/now) DateTimeFormatter/ISO_INSTANT))


(defn make-temperature [{:keys [location sensor]}]
  {:value (rand-temp)
   :unit "°C"
   :timestamp (instant-time-string)
   :location location
   :status "active"
   :sensor_id sensor
   :sensor_type "temperature"
   :description (str "Temmperature sensor in " location)})


(defn temperature-by-location [location]
  (make-temperature {:location location
                     :sensor (location->sensor location)}))


(defn temperature-by-sensor [sensor]
  (make-temperature {:location (sensor->location sensor)
                     :sensor sensor}))
