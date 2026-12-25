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

# [START translate_v3_translationservice_batch_translate_document]
import sys

import google.api_core.exceptions
from google.cloud import translate_v3


def batch_translate_document(
    project_id: str,
    location_id: str,
    input_uri: str,
    output_uri_prefix: str,
) -> None:
    """Translates documents in batch from Cloud Storage.

    Args:
        project_id: Google Cloud project ID.
        location_id: Google Cloud location ID (for example, 'us-central1'). The
          'global' location is not supported for batch translation.
        input_uri: Cloud Storage URI of the input document.
        output_uri_prefix: Cloud Storage URI prefix for the translated output.
    """
    client = translate_v3.TranslationServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    source_language_code = "en-US"
    target_language_codes = ["fr", "es"]

    input_configs = [
        translate_v3.BatchDocumentInputConfig(
            gcs_source=translate_v3.GcsSource(input_uri=input_uri)
        )
    ]
    output_config = translate_v3.BatchDocumentOutputConfig(
        gcs_destination=translate_v3.GcsDestination(
            output_uri_prefix=output_uri_prefix
        )
    )

    request = translate_v3.BatchTranslateDocumentRequest(
        parent=parent,
        source_language_code=source_language_code,
        target_language_codes=target_language_codes,
        input_configs=input_configs,
        output_config=output_config,
    )

    try:
        operation = client.batch_translate_document(request=request)
        print("Waiting for batch translation operation to complete...")
        response = operation.result()

        print(f"Total characters: {response.total_characters}")
        print(f"Total pages: {response.total_pages}")
        print(f"Translated pages: {response.translated_pages}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: batch_translate_document failed for project_id={project_id} "
            f"location_id={location_id} input_uri={input_uri} "
            f"output_uri_prefix={output_uri_prefix}: {err}",
            file=sys.stderr,
        )
        raise
# [END translate_v3_translationservice_batch_translate_document]