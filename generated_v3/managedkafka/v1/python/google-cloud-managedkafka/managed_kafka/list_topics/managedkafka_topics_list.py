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

# [START managedkafka_v1_managedkafka_topics_list]
import sys

import google.api_core.exceptions
from google.cloud import managedkafka_v1

client = managedkafka_v1.ManagedKafkaClient()


def list_topics(project_id: str, location_id: str, cluster_id: str) -> None:
    """Lists topics within a Managed Service for Apache Kafka cluster.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud region where the Kafka cluster is located
          (for example, 'us-central1').
        cluster_id: The ID of the Kafka cluster whose topics are to be listed
          (for example, 'example-cluster-id').
    """
    parent = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"

    try:
        response = client.list_topics(parent=parent)
        for topic in response:
            print(f"Topic: {topic.name}")
            print(f"Partition count: {topic.partition_count}")
            print(f"Replication factor: {topic.replication_factor}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list topics for project={project_id}, "
            f"location={location_id}, cluster={cluster_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END managedkafka_v1_managedkafka_topics_list]