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

# [START apihub_v1_apihub_spec_get]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1

client = apihub_v1.ApiHubClient(transport="rest")


def get_spec(
    project_id: str,
    location_id: str,
    api_id: str,
    version_id: str,
    spec_id: str,
) -> None:
    """Retrieves a spec from API Hub.

    Args:
        project_id: The Google Cloud project ID hosting the API Hub instance.
        location_id: The Google Cloud location of the API Hub instance (for
          example, 'global' or 'us-central1').
        api_id: The ID of the API resource containing the version and spec.
          This can be caller-chosen or server-generated when creating the API.
        version_id: The ID of the API version containing the spec. This can be
          caller-chosen or server-generated when creating the version.
        spec_id: The ID of the spec to retrieve. This can be caller-chosen or
          server-generated when creating the spec.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/apis/{api_id}/"
        f"versions/{version_id}/specs/{spec_id}"
    )

    request = apihub_v1.GetSpecRequest(name=name)

    try:
        response = client.get_spec(request=request)
        print(f"Retrieved spec: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get spec {spec_id} in project {project_id}, "
            f"location {location_id}, api {api_id}, version {version_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END apihub_v1_apihub_spec_get]