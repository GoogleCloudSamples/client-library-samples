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

# [START dataplex_v1_businessglossaryservice_glossarycategory_delete]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1

client = dataplex_v1.BusinessGlossaryServiceClient()


def delete_glossary_category(
    location_id: str, glossary_id: str, category_id: str, project_id: str
) -> None:
    """Delete a glossary category in Google Cloud Dataplex.

    Args:
        location_id: The Google Cloud region where the glossary is located.
        glossary_id: The identifier of the glossary containing the category to delete.
        category_id: The identifier of the glossary category to delete.
        project_id: The Google Cloud project ID.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"glossaries/{glossary_id}/categories/{category_id}"
    )

    try:
        client.delete_glossary_category(name=name)
        print(f"Deleted glossary category: {category_id}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: DeleteGlossaryCategory request failed for category {category_id} "
            f"in glossary {glossary_id}, location {location_id}, project {project_id}: {exc}",
            file=sys.stderr,
        )


# [END dataplex_v1_businessglossaryservice_glossarycategory_delete]