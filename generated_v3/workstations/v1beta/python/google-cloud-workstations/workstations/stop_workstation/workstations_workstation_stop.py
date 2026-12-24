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

# [START workstations_v1beta_workstations_stop_workstation]
import sys

import google.api_core.exceptions
from google.cloud import workstations_v1beta

client = workstations_v1beta.WorkstationsClient()


def stop_workstation(
    project_id: str,
    location_id: str,
    workstation_cluster_id: str,
    workstation_config_id: str,
    workstation_id: str,
) -> None:
    """Stops an existing Cloud Workstation.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the workstation cluster is located.
        workstation_cluster_id: The ID of the workstation cluster.
        workstation_config_id: The ID of the workstation configuration.
        workstation_id: The ID of the workstation to stop.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"workstationClusters/{workstation_cluster_id}/"
        f"workstationConfigs/{workstation_config_id}/"
        f"workstations/{workstation_id}"
    )

    request = workstations_v1beta.StopWorkstationRequest(name=name)

    try:
        operation = client.stop_workstation(request=request)
        response = operation.result()
        print(f"Stopped workstation: {response.name}")
        if response.display_name:
            print(f"Display Name: {response.display_name}")
        if response.create_time:
            print(f"Creation Date: {response.create_time}")
        print(f"State: {response.state.name}")
        print(f"UID: {response.uid}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to stop workstation project_id={project_id} "
            f"location={location_id} workstation_cluster_id={workstation_cluster_id} "
            f"workstation_config_id={workstation_config_id} "
            f"workstation_id={workstation_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END workstations_v1beta_workstations_stop_workstation]