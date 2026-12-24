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

# [START dataplex_v1_businessglossaryservice_glossarycategory_update]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1
from google.protobuf import field_mask_pb2

client = dataplex_v1.BusinessGlossaryServiceClient()


def update_glossary_category(location_id: str, project_id: str, glossary_id: str, category_id: str) -> None:
    """Updates the description of a glossary category in Dataplex.

    Args:
        location_id: The Google Cloud region where the glossary is located (for example, 'us-central1').
        project_id: The Google Cloud project ID.
        glossary_id: The identifier of the parent Glossary.
        category_id: The identifier of the GlossaryCategory to update.
    """
    category = dataplex_v1.GlossaryCategory(
        name=f"projects/{project_id}/locations/{location_id}/glossaries/{glossary_id}/categories/{category_id}",
        description="Updated category description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    request = dataplex_v1.UpdateGlossaryCategoryRequest(
        category=category,
        update_mask=update_mask,
    )

    try:
        response = client.update_glossary_category(request=request)
        print(f"Updated category name: {response.name}")
        print(f"Updated description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: update_glossary_category failed for project_id={project_id} "
            f"location_id={location_id} glossary_id={glossary_id} category_id={category_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END dataplex_v1_businessglossaryservice_glossarycategory_update]