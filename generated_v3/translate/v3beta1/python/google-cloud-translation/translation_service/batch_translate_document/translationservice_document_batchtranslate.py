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

# [START translate_v3beta1_translationservice_batch_translate_document]
import sys

import google.api_core.exceptions
from google.cloud import translate_v3beta1

client = translate_v3beta1.TranslationServiceClient()


def batch_translate_document(
    project_id: str,
    location_id: str,
    input_uri: str,
    output_uri_prefix: str,
) -> None:
    """Translates documents in batch from Google Cloud Storage.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud regional location ID (for example, 'us-central1').
        input_uri: The Google Cloud Storage URI of the source document.
        output_uri_prefix: The Google Cloud Storage URI prefix for the translated output.
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    target_language_codes = ["es-ES"]
    input_configs = [
        translate_v3beta1.BatchDocumentInputConfig(
            gcs_source=translate_v3beta1.GcsSource(input_uri=input_uri)
        )
    ]
    output_config = translate_v3beta1.BatchDocumentOutputConfig(
        gcs_destination=translate_v3beta1.GcsDestination(
            output_uri_prefix=output_uri_prefix
        )
    )
    source_language_code = "en-US"

    request = translate_v3beta1.BatchTranslateDocumentRequest(
        parent=parent,
        source_language_code=source_language_code,
        target_language_codes=target_language_codes,
        input_configs=input_configs,
        output_config=output_config,
    )

    try:
        operation = client.batch_translate_document(request=request)
        response = operation.result()

        print(f"Total pages: {response.total_pages}")
        print(f"Translated pages: {response.translated_pages}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: batch_translate_document failed for project_id={project_id} "
            f"location_id={location_id} input_uri={input_uri} "
            f"output_uri_prefix={output_uri_prefix}: {error}",
            file=sys.stderr,
        )
        raise
# [END translate_v3beta1_translationservice_batch_translate_document]