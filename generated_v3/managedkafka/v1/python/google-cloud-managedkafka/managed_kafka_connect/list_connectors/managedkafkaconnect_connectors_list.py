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

# [START managedkafka_v1_managedkafkaconnect_connectors_list]
import sys

import google.api_core.exceptions
from google.cloud import managedkafka_v1


def list_connectors(
    project_id: str, location_id: str, connect_cluster_id: str
) -> None:
    """Lists connectors in a Managed Service for Apache Kafka Connect cluster.

    Args:
        project_id: The Google Cloud project ID containing the Kafka Connect cluster
            (for example, 'example-project-id').
        location_id: The Google Cloud region where the Kafka Connect cluster is
            located (for example, 'us-central1').
        connect_cluster_id: The ID of the existing Kafka Connect cluster to list
            connectors from (for example, 'example-connect-cluster').
    """
    client = managedkafka_v1.ManagedKafkaConnectClient()

    parent = (
        f"projects/{project_id}/locations/{location_id}"
        f"/connectClusters/{connect_cluster_id}"
    )

    try:
        response = client.list_connectors(parent=parent)
        for connector in response:
            print(f"Connector: {connector.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list connectors for project={project_id}, "
            f"location={location_id}, connect_cluster={connect_cluster_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END managedkafka_v1_managedkafkaconnect_connectors_list]