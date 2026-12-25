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

# [START translate_v3_translationservice_batch_translate_text]
import sys

import google.api_core.exceptions
from google.cloud import translate_v3


def batch_translate_text(
    project_id: str,
    location_id: str,
    gcs_input_uri: str,
    gcs_output_uri: str,
) -> None:
    """Translates a batch of text files using Cloud Translation.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the batch translation job runs (for example, 'us-central1').
        gcs_input_uri: The Google Cloud Storage URI of the input file to translate (for example, 'gs://bucket-name/input.txt').
        gcs_output_uri: The Google Cloud Storage URI prefix for the translation output directory (for example, 'gs://bucket-name/output/').
    """
    client = translate_v3.TranslationServiceClient()

    target_language_codes = ["es"]
    parent = f"projects/{project_id}/locations/{location_id}"
    output_config = translate_v3.OutputConfig(
        gcs_destination=translate_v3.GcsDestination(
            output_uri_prefix=gcs_output_uri
        )
    )
    source_language_code = "en"
    input_configs = [
        translate_v3.InputConfig(
            gcs_source=translate_v3.GcsSource(input_uri=gcs_input_uri),
            mime_type="text/plain",
        )
    ]

    request = translate_v3.BatchTranslateTextRequest(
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
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the input and output Cloud Storage resources exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: BatchTranslateText request failed for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END translate_v3_translationservice_batch_translate_text]