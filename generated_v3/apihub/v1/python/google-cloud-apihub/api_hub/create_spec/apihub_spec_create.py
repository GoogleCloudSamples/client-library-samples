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

# [START apihub_v1_apihub_spec_create]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1


def create_spec(project_id: str, location_id: str, api_id: str, version_id: str, spec_id: str) -> None:
    """Creates a spec for an API version in API Hub.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        api_id: ID of the Api (for example, 'example-api-id')
        version_id: ID of the Version (for example, 'example-version-id')
        spec_id: The ID to use for the spec, which will become the final component of the spec's resource name.
    """
    client = apihub_v1.ApiHubClient(transport="rest")
    parent = f"projects/{project_id}/locations/{location_id}/apis/{api_id}/versions/{version_id}"

    spec_type = apihub_v1.AttributeValues(
        attribute=f"projects/{project_id}/locations/{location_id}/attributes/system-spec-type",
        enum_values=apihub_v1.AttributeValues.EnumAttributeValues(
            values=[apihub_v1.Attribute.AllowedValue(id="openapi")]
        ),
    )
    contents = apihub_v1.SpecContents(
        contents=b'{"openapi": "3.0.0", "info": {"title": "Example API", "version": "1.0.0"}, "paths": {}}',
        mime_type="application/json",
    )
    spec = apihub_v1.Spec(
        display_name="example-spec",
        spec_type=spec_type,
        contents=contents,
    )

    try:
        response = client.create_spec(
            parent=parent,
            spec_id=spec_id,
            spec=spec,
        )
        print(f"Create Time: {response.create_time}")
        print(f"Display Name: {response.display_name}")
        print(f"Resource ID: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: create_spec failed for project_id={project_id}, "
            f"location_id={location_id}, api_id={api_id}, "
            f"version_id={version_id}, spec_id={spec_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihub_spec_create]