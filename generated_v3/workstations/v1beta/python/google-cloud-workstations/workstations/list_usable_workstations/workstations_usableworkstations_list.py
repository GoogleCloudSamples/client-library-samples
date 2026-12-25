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

# [START workstations_v1beta_workstations_usableworkstations_list]
import sys

import google.api_core.exceptions
from google.cloud import workstations_v1beta

client = workstations_v1beta.WorkstationsClient()


def list_usable_workstations(
    project_id: str,
    location_id: str,
    workstation_cluster_id: str,
    workstation_config_id: str,
) -> None:
    """Lists usable workstations in a workstation configuration.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the workstation
          cluster and configuration (for example, us-central1).
        workstation_cluster_id: The ID of the workstation cluster.
        workstation_config_id: The ID of the workstation configuration.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"workstationClusters/{workstation_cluster_id}/"
        f"workstationConfigs/{workstation_config_id}"
    )

    request = workstations_v1beta.ListUsableWorkstationsRequest(parent=parent)

    try:
        response = client.list_usable_workstations(request=request)
        for workstation in response:
            print(f"Workstation name: {workstation.name}")
            print(f"State: {workstation.state}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list usable workstations for "
            f"project_id={project_id}, location_id={location_id}, "
            f"workstation_cluster_id={workstation_cluster_id}, "
            f"workstation_config_id={workstation_config_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END workstations_v1beta_workstations_usableworkstations_list]