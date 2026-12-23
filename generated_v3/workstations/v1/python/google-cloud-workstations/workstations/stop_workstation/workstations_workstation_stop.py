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

# [START workstations_v1_workstations_stop_workstation]
import sys

import google.api_core.exceptions
from google.cloud import workstations_v1

client = workstations_v1.WorkstationsClient()


def stop_workstation(
    project_id: str,
    location_id: str,
    workstation_cluster_id: str,
    workstation_config_id: str,
    workstation_id: str,
) -> None:
    """Stops a running workstation.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region ID (for example, "us-central1").
        workstation_cluster_id: The caller-chosen identifier of the workstation cluster.
        workstation_config_id: The caller-chosen identifier of the workstation configuration.
        workstation_id: The caller-chosen identifier of the workstation to stop.
    """
    name = client.workstation_path(
        project_id,
        location_id,
        workstation_cluster_id,
        workstation_config_id,
        workstation_id,
    )

    request = workstations_v1.StopWorkstationRequest(
        name=name,
    )

    try:
        # StopWorkstation starts a long-running operation; wait for it to complete.
        operation = client.stop_workstation(request=request)
        response = operation.result()
        print(f"Stopped workstation: {response.name}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to stop workstation {workstation_id} in "
            f"project={project_id} location={location_id} "
            f"cluster={workstation_cluster_id} config={workstation_config_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END workstations_v1_workstations_stop_workstation]