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

# [START alloydb_v1beta_alloydbadmin_inject_fault]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1beta

client = alloydb_v1beta.AlloyDBAdminClient()


def inject_fault(
    project_id: str, location_id: str, cluster_id: str, instance_id: str
) -> None:
    """Injects a fault into an AlloyDB instance.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region of the AlloyDB instance.
        cluster_id: The AlloyDB cluster ID containing the instance.
        instance_id: The AlloyDB instance ID to inject the fault into.
    """
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}/instances/{instance_id}"
    fault_type = alloydb_v1beta.InjectFaultRequest.FaultType.STOP_VM

    request = alloydb_v1beta.InjectFaultRequest(
        name=name,
        fault_type=fault_type,
    )

    try:
        operation = client.inject_fault(request=request)
        response = operation.result()
        print(f"Fault injected into instance: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to inject fault into instance (project_id={project_id}, "
            f"location_id={location_id}, cluster_id={cluster_id}, instance_id={instance_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1beta_alloydbadmin_inject_fault]