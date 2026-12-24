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

# [START dlp_v2_dlpservice_deidentify_content]
import sys

import google.api_core.exceptions
from google.cloud import dlp_v2

client = dlp_v2.DlpServiceClient()


def deidentify_content(project_id: str) -> None:
    """Use the deidentify_content method

    Args:
        project_id: The Google Cloud project ID.
    """
    parent = f"projects/{project_id}"

    primitive_transformation = dlp_v2.PrimitiveTransformation(
        replace_with_info_type_config=dlp_v2.ReplaceWithInfoTypeConfig()
    )
    transformation = dlp_v2.InfoTypeTransformations.InfoTypeTransformation(
        primitive_transformation=primitive_transformation
    )
    deidentify_config = dlp_v2.DeidentifyConfig(
        info_type_transformations=dlp_v2.InfoTypeTransformations(
            transformations=[transformation]
        )
    )

    inspect_config = dlp_v2.InspectConfig(
        info_types=[
            dlp_v2.InfoType(name="EMAIL_ADDRESS"),
            dlp_v2.InfoType(name="PHONE_NUMBER"),
        ],
        min_likelihood=dlp_v2.Likelihood.POSSIBLE,
    )

    item = dlp_v2.ContentItem(
        value="Contact support at support@example.com or call 555-0123."
    )

    try:
        request = dlp_v2.DeidentifyContentRequest(
            parent=parent,
            deidentify_config=deidentify_config,
            inspect_config=inspect_config,
            item=item,
        )
        response = client.deidentify_content(request=request)
        print(f"De-identified content: {response.item.value}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeidentifyContent request failed for project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dlp_v2_dlpservice_deidentify_content]