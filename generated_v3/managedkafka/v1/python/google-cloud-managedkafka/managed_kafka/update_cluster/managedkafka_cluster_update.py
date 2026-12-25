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

# [START managedkafka_v1_managedkafka_cluster_update]
import sys

import google.api_core.exceptions
from google.cloud import managedkafka_v1
from google.protobuf import field_mask_pb2

client = managedkafka_v1.ManagedKafkaClient()


def update_cluster(project_id: str, location_id: str, cluster_id: str) -> None:
    """Updates an Apache Kafka cluster.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region of the Kafka cluster (for example, 'us-central1').
        cluster_id: The ID of the Apache Kafka cluster to update.
    """
    cluster = managedkafka_v1.Cluster(
        name=f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}",
        labels={"env": "test"},
    )
    update_mask = field_mask_pb2.FieldMask(paths=["labels"])

    try:
        operation = client.update_cluster(
            cluster=cluster,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated cluster: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: Cluster update failed for project_id={project_id}, "
            f"location_id={location_id}, cluster_id={cluster_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END managedkafka_v1_managedkafka_cluster_update]