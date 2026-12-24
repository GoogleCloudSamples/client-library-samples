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

# [START workstations_v1beta_workstations_workstation_create]
import sys

import google.api_core.exceptions
from google.cloud import workstations_v1beta

client = workstations_v1beta.WorkstationsClient()


def create_workstation(
    workstation_id: str,
    project_id: str,
    location_id: str,
    workstation_cluster_id: str,
    workstation_config_id: str,
) -> None:
    """Use the create_workstation method.

    Args:
        workstation_id: The caller-specified ID to assign to the new workstation.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the workstation cluster and configuration.
        workstation_cluster_id: The ID of the parent workstation cluster.
        workstation_config_id: The ID of the parent workstation configuration.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"workstationClusters/{workstation_cluster_id}/"
        f"workstationConfigs/{workstation_config_id}"
    )
    workstation = workstations_v1beta.Workstation(
        display_name="Workstation instance for development",
    )

    try:
        operation = client.create_workstation(
            parent=parent,
            workstation_id=workstation_id,
            workstation=workstation,
        )
        response = operation.result()
        print(f"Created workstation: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Check that the workstation ID is unique and not already in use: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the parent workstation configuration exists and the IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateWorkstation request failed for workstation {workstation_id} in configuration {workstation_config_id}, cluster {workstation_cluster_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END workstations_v1beta_workstations_workstation_create]