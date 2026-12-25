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

# [START workstations_v1beta_workstations_workstationconfig_delete]
import sys

import google.api_core.exceptions
from google.cloud import workstations_v1beta

client = workstations_v1beta.WorkstationsClient()


def delete_workstation_config(
    project_id: str,
    location_id: str,
    workstation_cluster_id: str,
    workstation_config_id: str,
) -> None:
    """Delete a workstation configuration.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the workstation cluster is located (for example, "us-central1").
        workstation_cluster_id: The ID of the parent workstation cluster.
        workstation_config_id: The ID of the workstation configuration to delete.
    """
    name = client.workstation_config_path(
        project_id, location_id, workstation_cluster_id, workstation_config_id
    )

    try:
        operation = client.delete_workstation_config(name=name)
        try:
            response = operation.result()
            deleted_name = response.name if response and response.name else name
        except google.api_core.exceptions.GoogleAPICallError:
            if (
                operation.operation.done
                and not operation.operation.HasField("error")
                and not operation.operation.HasField("response")
            ):
                deleted_name = name
            else:
                raise
        print(f"Deleted workstation configuration: {deleted_name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete workstation configuration {workstation_config_id} "
            f"in cluster {workstation_cluster_id} ({project_id}/{location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END workstations_v1beta_workstations_workstationconfig_delete]