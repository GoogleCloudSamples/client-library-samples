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

# [START managedkafka_v1_managedkafka_consumergroups_list]
import sys

import google.api_core.exceptions
from google.cloud import managedkafka_v1

client = managedkafka_v1.ManagedKafkaClient()


def list_consumer_groups(project_id: str, location_id: str, cluster_id: str) -> None:
    """Lists consumer groups in an Apache Kafka cluster.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        cluster_id: ID of the Cluster (for example, 'example-cluster-id')
    """
    parent = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"

    request = managedkafka_v1.ListConsumerGroupsRequest(
        parent=parent,
    )

    try:
        response = client.list_consumer_groups(request=request)
        for consumer_group in response:
            print(f"Consumer group name: {consumer_group.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: list_consumer_groups failed for project_id={project_id}, "
            f"location_id={location_id}, cluster_id={cluster_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END managedkafka_v1_managedkafka_consumergroups_list]