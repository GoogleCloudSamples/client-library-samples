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

# [START dataplex_v1_businessglossaryservice_glossarycategory_get]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1

client = dataplex_v1.BusinessGlossaryServiceClient()


def get_glossary_category(location_id: str, glossary_id: str, category_id: str, project_id: str) -> None:
    """Retrieve a Dataplex glossary category by resource name.

    Args:
        location_id: The Google Cloud region where the glossary category is located (for example, 'us-central1').
        glossary_id: The caller-chosen identifier of the parent glossary (for example, 'example-glossary-id').
        category_id: The caller-chosen identifier of the glossary category to retrieve (for example, 'example-category-id').
        project_id: The Google Cloud project ID.
    """
    name = f"projects/{project_id}/locations/{location_id}/glossaries/{glossary_id}/categories/{category_id}"

    request = dataplex_v1.GetGlossaryCategoryRequest(
        name=name,
    )

    try:
        response = client.get_glossary_category(request=request)
        print(f"Resource ID: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"UID: {response.uid}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to retrieve glossary category {category_id} in glossary {glossary_id} "
            f"(project_id={project_id}, location_id={location_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END dataplex_v1_businessglossaryservice_glossarycategory_get]