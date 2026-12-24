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

# [START vision_v1p4beta1_imageannotator_async_batch_annotate_files]
import sys

import google.api_core.exceptions
from google.cloud import vision_v1
from google.cloud import vision_v1p4beta1


def async_batch_annotate_files(gcs_input_uri: str, gcs_output_uri: str) -> None:
    """Perform asynchronous batch annotation of files in Google Cloud Storage.

    Args:
        gcs_input_uri: The Google Cloud Storage URI of the input file to annotate.
        gcs_output_uri: The Google Cloud Storage URI prefix where annotation results will be stored.
    """
    client = vision_v1p4beta1.ImageAnnotatorClient()

    feature = vision_v1p4beta1.Feature(
        type_=vision_v1p4beta1.Feature.Type.DOCUMENT_TEXT_DETECTION
    )
    input_config = vision_v1p4beta1.InputConfig(
        gcs_source=vision_v1p4beta1.GcsSource(uri=gcs_input_uri),
        mime_type="application/pdf",
    )
    output_config = vision_v1p4beta1.OutputConfig(
        gcs_destination=vision_v1p4beta1.GcsDestination(uri=gcs_output_uri),
        batch_size=20,
    )
    async_request = vision_v1p4beta1.AsyncAnnotateFileRequest(
        features=[feature],
        input_config=input_config,
        output_config=output_config,
    )
    requests = [async_request]

    try:
        operation = client.async_batch_annotate_files(requests=requests)
        # The Vision API backend unpacks operation responses as vision_v1 types.
        operation._result_type = vision_v1.AsyncBatchAnnotateFilesResponse
        response = operation.result(timeout=420)

        print(f"Batch file annotation completed for input: {gcs_input_uri}")
        for file_response in response.responses:
            print(
                f"Results stored at prefix: {file_response.output_config.gcs_destination.uri}"
            )
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the input file and output destination exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.InvalidArgument as e:
        print(
            f"Error: Check the request configuration and supported file formats: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: AsyncBatchAnnotateFiles failed for input {gcs_input_uri}: {e}",
            file=sys.stderr,
        )
# [END vision_v1p4beta1_imageannotator_async_batch_annotate_files]