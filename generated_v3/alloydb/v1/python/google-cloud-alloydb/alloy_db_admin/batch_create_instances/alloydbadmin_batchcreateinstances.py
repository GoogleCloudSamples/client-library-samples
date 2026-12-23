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

# [START alloydb_v1_alloydbadmin_instances_batchcreate]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1

client = alloydb_v1.AlloyDBAdminClient()


def batch_create_instances(project_id: str, location_id: str, cluster_id: str) -> None:
    """Creates multiple instances within an AlloyDB cluster simultaneously.

    Args:
        project_id: The Google Cloud project ID hosting the AlloyDB cluster.
        location_id: The Google Cloud region where the cluster is located (for example, 'us-central1').
        cluster_id: The identifier of the existing AlloyDB cluster.
    """
    parent = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"

    instance_config = alloydb_v1.Instance(
        instance_type=alloydb_v1.Instance.InstanceType.READ_POOL,
        read_pool_config=alloydb_v1.Instance.ReadPoolConfig(node_count=1),
    )
    create_request = alloydb_v1.CreateInstanceRequest(
        parent=parent,
        instance_id="example-read-instance",
        instance=instance_config,
    )
    requests = alloydb_v1.CreateInstanceRequests(
        create_instance_requests=[create_request]
    )

    try:
        operation = client.batch_create_instances(
            request=alloydb_v1.BatchCreateInstancesRequest(
                parent=parent,
                requests=requests,
            )
        )
        response = operation.result()
        for instance in response.instances:
            print(f"Created instance: {instance.name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to batch create instances for project={project_id}, location={location_id}, cluster={cluster_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1_alloydbadmin_instances_batchcreate]