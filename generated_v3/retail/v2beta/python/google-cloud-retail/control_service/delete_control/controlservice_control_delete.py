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

# [START retail_v2beta_controlservice_control_delete]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2beta

client = retail_v2beta.ControlServiceClient()


def delete_control(
    location_id: str, catalog_id: str, control_id: str, project_id: str
) -> None:
    """Use the delete_control method

    Args:
        location_id: The Google Cloud location for the catalog, such as 'global'.
        catalog_id: The ID of the Retail catalog, such as 'default_catalog'.
        control_id: The ID of the Control to delete.
        project_id: The Google Cloud project ID.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"catalogs/{catalog_id}/controls/{control_id}"
    )

    request = retail_v2beta.DeleteControlRequest(name=name)

    try:
        client.delete_control(request=request)
        print(f"Deleted control: {name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: DeleteControl request failed for control {control_id} "
            f"in project {project_id} and location {location_id}: {exc}",
            file=sys.stderr,
        )
# [END retail_v2beta_controlservice_control_delete]