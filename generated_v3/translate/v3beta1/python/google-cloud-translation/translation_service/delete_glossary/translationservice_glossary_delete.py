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

# [START translate_v3beta1_translationservice_glossary_delete]
import sys

import google.api_core.exceptions
from google.cloud import translate_v3beta1

client = translate_v3beta1.TranslationServiceClient()


def delete_glossary(project_id: str, location_id: str, glossary_id: str) -> None:
    """Use the delete_glossary method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the glossary is located, such as us-central1.
        glossary_id: The caller-chosen identifier of the glossary to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/glossaries/{glossary_id}"

    try:
        operation = client.delete_glossary(name=name)
        response = operation.result()
        print(f"Deleted glossary: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteGlossary operation failed for glossary {glossary_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END translate_v3beta1_translationservice_glossary_delete]