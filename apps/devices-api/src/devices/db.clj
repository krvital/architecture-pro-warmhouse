(ns devices.db)

(def db
  (atom {#uuid "c57dcfc5-116a-4d88-89a1-e970195dedd4"
         {:id #uuid "c57dcfc5-116a-4d88-89a1-e970195dedd4"
          :user_id #uuid "f8acbcec-af10-42e0-86f7-4ea54f073fa7"
          :name "Zuxel Something"
          :type "sensor"
          :status "online"}

         #uuid "342dcf66-229f-432a-a7d6-123a5672181f"
         {:id #uuid "342dcf66-229f-432a-a7d6-123a5672181f"
          :user_id #uuid "f8acbcec-af10-42e0-86f7-4ea54f073fa7"
          :name "Cisco Something"
          :type "sensor"
          :status "online"}}))

(defn find-by [user-id]
  @db)

(defn find-by-id [id]
  (get @db id))

(defn create! [data]
  (let [device-id (random-uuid)
        device-data (assoc data
                           :id device-id
                           :status "online")
        devices (swap! db assoc device-id device-data)]
    (get devices device-id)))

(defn update! [id data]
  (let [devices (swap! db update id merge data)]
    (get devices id)))

(defn delete! [id]
  (swap! db dissoc id))
