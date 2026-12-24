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

# [START workstations_v1_workstations_workstation_delete]
import sys

import google.api_core.exceptions
from google.cloud import workstations_v1

client = workstations_v1.WorkstationsClient()


def delete_workstation(
    project_id: str,
    location_id: str,
    workstation_cluster_id: str,
    workstation_config_id: str,
    workstation_id: str,
) -> None:
    """Deletes an existing workstation.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region for the workstation cluster.
        workstation_cluster_id: The ID of the workstation cluster.
        workstation_config_id: The ID of the workstation configuration.
        workstation_id: The ID of the workstation to delete.
    """
    name = client.workstation_path(
        project_id,
        location_id,
        workstation_cluster_id,
        workstation_config_id,
        workstation_id,
    )

    request = workstations_v1.DeleteWorkstationRequest(name=name)

    operation = None
    try:
        operation = client.delete_workstation(request=request)
        response = operation.result()
        print(f"Deleted workstation: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        if (
            operation is not None
            and operation.operation.done
            and not operation.operation.HasField("error")
            and not operation.operation.HasField("response")
        ):
            print(f"Deleted workstation: {name}")
        else:
            print(
                f"error: failed to delete workstation {workstation_id} in cluster {workstation_cluster_id}, config {workstation_config_id}, location {location_id}, project {project_id}: {exc}",
                file=sys.stderr,
            )
            raise
# [END workstations_v1_workstations_workstation_delete]