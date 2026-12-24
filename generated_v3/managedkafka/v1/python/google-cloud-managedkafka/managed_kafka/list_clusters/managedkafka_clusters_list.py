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

# [START managedkafka_v1_managedkafka_clusters_list]
import sys

import google.api_core.exceptions
from google.cloud import managedkafka_v1

client = managedkafka_v1.ManagedKafkaClient()


def list_clusters(project_id: str, location_id: str) -> None:
    """List Apache Kafka clusters in a specified Google Cloud project and location.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud region where the service is located (for
          example, 'us-central1').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = managedkafka_v1.ListClustersRequest(
        parent=parent,
    )

    try:
        response = client.list_clusters(request=request)
        for cluster in response:
            print(f"Cluster name: {cluster.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: list_clusters failed for project_id={project_id} location_id={location_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END managedkafka_v1_managedkafka_clusters_list]