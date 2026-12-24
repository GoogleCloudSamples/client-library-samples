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

# [START apihub_v1_apihub_spec_delete]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1


def delete_spec(
    project_id: str,
    location_id: str,
    api_id: str,
    version_id: str,
    spec_id: str,
) -> None:
    """Deletes a specification from an API version in API Hub.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the API Hub instance is hosted.
        api_id: The ID of the parent API.
        version_id: The ID of the parent API version.
        spec_id: The ID of the spec to delete.
    """
    client = apihub_v1.ApiHubClient(transport="rest")
    name = f"projects/{project_id}/locations/{location_id}/apis/{api_id}/versions/{version_id}/specs/{spec_id}"

    try:
        client.delete_spec(name=name)
        print(f"Deleted spec: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete spec {spec_id} in project={project_id} "
            f"location={location_id} api={api_id} version={version_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihub_spec_delete]