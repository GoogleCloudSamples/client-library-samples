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

# [START workstations_v1beta_workstations_workstation_delete]
import sys
import time

import google.api_core.exceptions
from google.cloud import workstations_v1beta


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
        location_id: The Google Cloud region where the workstation cluster resides.
        workstation_cluster_id: The ID of the existing workstation cluster.
        workstation_config_id: The ID of the existing workstation configuration.
        workstation_id: The ID of the existing workstation to delete.
    """
    client = workstations_v1beta.WorkstationsClient()
    name = client.workstation_path(
        project_id,
        location_id,
        workstation_cluster_id,
        workstation_config_id,
        workstation_id,
    )

    try:
        operation = client.delete_workstation(name=name)
        print(f"Waiting for workstation deletion to complete: {name}")
        while not operation.done():
            time.sleep(5)
        err = operation.exception()
        if err is not None and (
            "Long-running operation had neither response nor error set"
            not in str(err)
        ):
            raise err
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete workstation {workstation_id} "
            f"(project_id={project_id}, location_id={location_id}, "
            f"workstation_cluster_id={workstation_cluster_id}, "
            f"workstation_config_id={workstation_config_id}): {error}",
            file=sys.stderr,
        )
        raise

    print(f"Deleted workstation: {workstation_id}")
# [END workstations_v1beta_workstations_workstation_delete]