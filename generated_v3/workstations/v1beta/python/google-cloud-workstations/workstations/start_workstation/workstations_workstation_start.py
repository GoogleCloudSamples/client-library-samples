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

# [START workstations_v1beta_workstations_start_workstation]
import sys

import google.api_core.exceptions
from google.cloud import workstations_v1beta

client = workstations_v1beta.WorkstationsClient()


def start_workstation(
    project_id: str,
    location_id: str,
    workstation_cluster_id: str,
    workstation_config_id: str,
    workstation_id: str,
) -> None:
    """Starts a Cloud Workstation and waits for the operation to complete.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the workstation cluster is located.
        workstation_cluster_id: The ID of the parent workstation cluster.
        workstation_config_id: The ID of the parent workstation configuration.
        workstation_id: The ID of the workstation to start.
    """
    name = client.workstation_path(
        project_id,
        location_id,
        workstation_cluster_id,
        workstation_config_id,
        workstation_id,
    )

    request = workstations_v1beta.StartWorkstationRequest(
        name=name,
    )

    try:
        # StartWorkstation is a long-running operation; wait for completion.
        operation = client.start_workstation(request=request)
        response = operation.result()
        print(f"Started workstation: {response.name}")
        print(f"Workstation state: {response.state}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to start workstation {workstation_id} in "
            f"project={project_id}, location={location_id}, "
            f"cluster={workstation_cluster_id}, config={workstation_config_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END workstations_v1beta_workstations_start_workstation]