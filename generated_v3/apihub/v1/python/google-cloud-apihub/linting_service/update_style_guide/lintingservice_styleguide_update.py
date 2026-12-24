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

# [START apihub_v1_lintingservice_styleguide_update]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1
from google.protobuf import field_mask_pb2

client = apihub_v1.LintingServiceClient(transport="rest")


def update_style_guide(project_id: str, location_id: str, plugin_id: str) -> None:
    """Updates the style guide for an API Hub linting plugin.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID.
        plugin_id: The ID of the linting plugin that owns the style guide.
    """
    style_guide_name = (
        f"projects/{project_id}/locations/{location_id}/plugins/{plugin_id}/styleGuide"
    )

    style_guide = apihub_v1.StyleGuide(
        name=style_guide_name,
        linter=apihub_v1.Linter.SPECTRAL,
        contents=apihub_v1.StyleGuideContents(
            mime_type="application/yaml",
            contents=b"rules:\n  operation-description:\n    description: Operation must have description.\n    recommended: true\n",
        ),
    )
    update_mask = field_mask_pb2.FieldMask(paths=["contents"])

    try:
        response = client.update_style_guide(
            style_guide=style_guide,
            update_mask=update_mask,
        )
        print(f"Updated style guide: {response.name}")
        print(f"Linter: {response.linter.name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: update_style_guide failed for project_id={project_id}, "
            f"location_id={location_id}, plugin_id={plugin_id}: {err.message}",
            file=sys.stderr,
        )
        raise


# [END apihub_v1_lintingservice_styleguide_update]