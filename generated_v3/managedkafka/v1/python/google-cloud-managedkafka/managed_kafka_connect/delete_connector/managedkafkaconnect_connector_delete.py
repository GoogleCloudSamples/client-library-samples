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

# [START managedkafka_v1_managedkafkaconnect_connector_delete]
import sys

import google.api_core.exceptions
from google.cloud import managedkafka_v1


def delete_connector(
    project_id: str,
    location_id: str,
    connect_cluster_id: str,
    connector_id: str,
) -> None:
    """Deletes a Kafka Connect connector.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        connect_cluster_id: The ID of the Kafka Connect cluster (for example, 'example-connectcluster-id').
        connector_id: The ID of the connector to delete (for example, 'example-connector-id').
    """
    client = managedkafka_v1.ManagedKafkaConnectClient()

    name = f"projects/{project_id}/locations/{location_id}/connectClusters/{connect_cluster_id}/connectors/{connector_id}"

    request = managedkafka_v1.DeleteConnectorRequest(
        name=name,
    )

    try:
        client.delete_connector(request=request)
        print(f"Deleted connector: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete connector {connector_id!r} in connect cluster {connect_cluster_id!r} (project={project_id!r}, location={location_id!r}): {e}",
            file=sys.stderr,
        )
        raise


# [END managedkafka_v1_managedkafkaconnect_connector_delete]