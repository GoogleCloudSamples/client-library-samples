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

# [START translate_v3beta1_translationservice_batch_translate_text]
import sys

import google.api_core.exceptions
from google.cloud import translate_v3beta1


def batch_translate_text(
    project_id: str,
    location_id: str,
    gcs_input_uri: str,
    gcs_output_uri: str,
) -> None:
    """Translate a batch of text documents stored in Cloud Storage.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'us-central1'). The
            'global' location is not supported.
        gcs_input_uri: Google Cloud Storage URI of the source text file to
            translate (for example, 'gs://bucket_name/input.tsv').
        gcs_output_uri: Google Cloud Storage URI prefix for the translation output
            directory (for example, 'gs://bucket_name/translation_output/'). Must
            end with a trailing forward slash.
    """
    client = translate_v3beta1.TranslationServiceClient()

    input_configs = [
        translate_v3beta1.InputConfig(
            gcs_source=translate_v3beta1.GcsSource(input_uri=gcs_input_uri),
            mime_type="text/plain",
        )
    ]
    output_config = translate_v3beta1.OutputConfig(
        gcs_destination=translate_v3beta1.GcsDestination(
            output_uri_prefix=gcs_output_uri
        )
    )
    target_language_codes = ["es-ES"]
    source_language_code = "en-US"
    parent = f"projects/{project_id}/locations/{location_id}"

    request = translate_v3beta1.BatchTranslateTextRequest(
        parent=parent,
        source_language_code=source_language_code,
        target_language_codes=target_language_codes,
        input_configs=input_configs,
        output_config=output_config,
    )

    try:
        operation = client.batch_translate_text(request=request)
        response = operation.result()
        print(f"Total characters: {response.total_characters}")
        print(f"Translated characters: {response.translated_characters}")
    except google.api_core.exceptions.InvalidArgument as e:
        print(
            "Error: Verify that the Cloud Storage URIs and language codes are"
            f" valid: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: BatchTranslateText request failed for project {project_id}"
            f" in location {location_id}: {e}",
            file=sys.stderr,
        )


# [END translate_v3beta1_translationservice_batch_translate_text]