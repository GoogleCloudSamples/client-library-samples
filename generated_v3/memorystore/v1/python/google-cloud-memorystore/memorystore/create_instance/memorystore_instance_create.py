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

# [START memorystore_v1_memorystore_instance_create]
import sys

import google.api_core.exceptions
from google.cloud import memorystore_v1


def create_instance(project_id: str, location_id: str, instance_id: str) -> None:
    """Creates a Memorystore for Valkey instance.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        instance_id: The ID to use for the instance (for example, 'example-instance').
    """
    client = memorystore_v1.MemorystoreClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    instance = memorystore_v1.Instance(
        shard_count=1,
        replica_count=0,
        node_type=memorystore_v1.Instance.NodeType.SHARED_CORE_NANO,
        mode=memorystore_v1.Instance.Mode.CLUSTER_DISABLED,
        persistence_config=memorystore_v1.PersistenceConfig(
            mode=memorystore_v1.PersistenceConfig.PersistenceMode.DISABLED,
        ),
        deletion_protection_enabled=False,
    )

    try:
        operation = client.create_instance(
            parent=parent,
            instance_id=instance_id,
            instance=instance,
        )
        response = operation.result()
        print(f"Created instance: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Node type: {response.node_type.name}")
        print(f"Shard count: {response.shard_count}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create Memorystore instance {instance_id} in {parent}: {e}",
            file=sys.stderr,
        )
        raise
# [END memorystore_v1_memorystore_instance_create]