# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START managedkafka_v1_managedkafka_cluster_delete]
import sys

import google.api_core.exceptions
from google.cloud import managedkafka_v1


def delete_cluster(project_id: str, location_id: str, cluster_id: str) -> None:
    """Deletes an Apache Kafka cluster.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region ID (for example, us-central1).
        cluster_id: The ID of the Managed Kafka cluster to delete.
    """
    client = managedkafka_v1.ManagedKafkaClient()
    name = client.cluster_path(project_id, location_id, cluster_id)

    request = managedkafka_v1.DeleteClusterRequest(
        name=name,
    )

    try:
        operation = client.delete_cluster(request=request)
        if operation.done():
            operation.result()
            print(f"Deleted cluster: {name}")
        else:
            print(f"Deletion initiated for cluster: {name}")
            print(f"Operation: {operation.operation.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete cluster {cluster_id} in "
            f"project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END managedkafka_v1_managedkafka_cluster_delete]