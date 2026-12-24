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

# [START managedkafka_v1_managedkafkaconnect_connectcluster_get]
import sys

import google.api_core.exceptions
from google.cloud import managedkafka_v1

client = managedkafka_v1.ManagedKafkaConnectClient()


def get_connect_cluster(
    project_id: str, location_id: str, connect_cluster_id: str
) -> None:
    """Gets details of an existing Kafka Connect cluster.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        connect_cluster_id: The caller-chosen ID of the Kafka Connect cluster (for example, 'example-connect-cluster').
    """
    name = f"projects/{project_id}/locations/{location_id}/connectClusters/{connect_cluster_id}"

    try:
        response = client.get_connect_cluster(name=name)
        print(f"Retrieved Connect cluster: {response.name}")
        print(f"Cluster state: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get Connect cluster {connect_cluster_id} in {project_id}/{location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END managedkafka_v1_managedkafkaconnect_connectcluster_get]