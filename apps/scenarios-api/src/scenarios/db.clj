(ns scenarios.db)

(def db
  (atom {#uuid "c57dcfc5-116a-4d88-89a1-e970195dedd4"
         {:id #uuid "c57dcfc5-116a-4d88-89a1-e970195dedd4"
          :user_id #uuid "f8acbcec-af10-42e0-86f7-4ea54f073fa7"
          :name "Turn-on lights in the evening"
          :description ""}

         #uuid "342dcf66-229f-432a-a7d6-123a5672181f"
         {:id #uuid "342dcf66-229f-432a-a7d6-123a5672181f"
          :user_id #uuid "f8acbcec-af10-42e0-86f7-4ea54f073fa7"
          :name "Turn-off lights in the morning"
          :description ""}}))


(defn find-by [user-id]
  @db)


(defn find-by-id [id]
  (get @db id))


(defn create! [data]
  (let [id (random-uuid)
        data (assoc data :id id)
        scenarios (swap! db assoc id data)]
    (get scenarios id)))


(defn update! [id data]
  (let [scenarios (swap! db update id merge data)]
    (get scenarios id)))


(defn delete! [id]
  (swap! db dissoc id))
