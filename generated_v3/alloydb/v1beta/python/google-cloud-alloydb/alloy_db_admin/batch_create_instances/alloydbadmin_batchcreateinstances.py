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

# [START alloydb_v1beta_alloydbadmin_instances_batchcreate]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1beta

client = alloydb_v1beta.AlloyDBAdminClient()


def batch_create_instances(project_id: str, location_id: str, cluster_id: str) -> None:
    """Create an AlloyDB primary instance in a batch request.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the AlloyDB cluster is located (for example, 'us-central1').
        cluster_id: The ID of the AlloyDB cluster under which instances are created.
    """
    parent = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"

    primary_instance = alloydb_v1beta.Instance(
        instance_type=alloydb_v1beta.Instance.InstanceType.PRIMARY,
        availability_type=alloydb_v1beta.Instance.AvailabilityType.ZONAL,
        machine_config=alloydb_v1beta.Instance.MachineConfig(cpu_count=2),
    )
    create_primary_request = alloydb_v1beta.CreateInstanceRequest(
        parent=parent,
        instance_id="example-primary-instance",
        instance=primary_instance,
    )

    requests = alloydb_v1beta.CreateInstanceRequests(
        create_instance_requests=[
            create_primary_request,
        ]
    )

    try:
        request = alloydb_v1beta.BatchCreateInstancesRequest(
            parent=parent,
            requests=requests,
        )
        operation = client.batch_create_instances(request=request)
        response = operation.result()

        for instance in response.instances:
            print(f"Created instance: {instance.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to batch create instances for project={project_id}, "
            f"location={location_id}, cluster={cluster_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1beta_alloydbadmin_instances_batchcreate]