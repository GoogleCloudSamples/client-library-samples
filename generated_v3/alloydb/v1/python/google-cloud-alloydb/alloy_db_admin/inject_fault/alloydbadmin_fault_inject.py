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

# [START alloydb_v1_alloydbadmin_inject_fault]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1

client = alloydb_v1.AlloyDBAdminClient()


def inject_fault(
    project_id: str, location_id: str, cluster_id: str, instance_id: str
) -> None:
    """Injects a fault into an AlloyDB instance.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the AlloyDB cluster resides
          (for example, 'us-central1').
        cluster_id: The ID of the AlloyDB cluster.
        instance_id: The ID of the AlloyDB instance where the fault is injected.
    """
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}/instances/{instance_id}"
    fault_type = alloydb_v1.InjectFaultRequest.FaultType.STOP_VM

    try:
        request = alloydb_v1.InjectFaultRequest(
            name=name,
            fault_type=fault_type,
        )
        operation = client.inject_fault(request=request)
        response = operation.result()
        print(f"Resource ID: {response.name}")
        if response.display_name:
            print(f"Display Name: {response.display_name}")
        if response.create_time:
            print(f"Creation Date: {response.create_time}")
        print(f"Instance Type: {response.instance_type.name}")
        print(f"IP Address: {response.ip_address}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: inject_fault failed for project={project_id}, "
            f"location={location_id}, cluster={cluster_id}, "
            f"instance={instance_id}: {error.message}",
            file=sys.stderr,
        )
        raise


# [END alloydb_v1_alloydbadmin_inject_fault]