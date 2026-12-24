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

# [START managedkafka_v1_managedkafkaconnect_restart_connector]
import sys

import google.api_core.exceptions
from google.cloud import managedkafka_v1


def restart_connector(
    project_id: str,
    location_id: str,
    connect_cluster_id: str,
    connector_id: str,
) -> None:
    """Restarts a Kafka Connect connector.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        connect_cluster_id: ID of the ConnectCluster (for example, 'example-connectcluster-id').
        connector_id: ID of the Connector (for example, 'example-connector-id').
    """
    client = managedkafka_v1.ManagedKafkaConnectClient()
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"connectClusters/{connect_cluster_id}/connectors/{connector_id}"
    )

    try:
        client.restart_connector(name=name)
        print(f"Connector restarted successfully: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to restart connector {connector_id} in connect cluster "
            f"{connect_cluster_id} (project={project_id}, location={location_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END managedkafka_v1_managedkafkaconnect_restart_connector]