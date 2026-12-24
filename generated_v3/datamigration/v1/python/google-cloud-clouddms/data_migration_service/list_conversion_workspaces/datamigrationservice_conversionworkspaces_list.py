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

# [START datamigration_v1_datamigrationservice_conversionworkspaces_list]
import sys

import google.api_core.exceptions
from google.cloud import clouddms_v1

client = clouddms_v1.DataMigrationServiceClient()


def list_conversion_workspaces(project_id: str, location_id: str) -> None:
    """List conversion workspaces in a given project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region.
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = clouddms_v1.ListConversionWorkspacesRequest(
        parent=parent,
    )

    try:
        page_result = client.list_conversion_workspaces(request=request)
        for conversion_workspace in page_result:
            print(f"Conversion workspace name: {conversion_workspace.name}")
            print(f"Display name: {conversion_workspace.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the location exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListConversionWorkspaces request failed for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END datamigration_v1_datamigrationservice_conversionworkspaces_list]