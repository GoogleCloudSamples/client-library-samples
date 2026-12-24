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

# [START vision_v1_imageannotator_async_batch_annotate_files]
import sys

import google.api_core.exceptions
from google.cloud import vision_v1

client = vision_v1.ImageAnnotatorClient()


def async_batch_annotate_files(bucket_name: str) -> None:
    """Performs asynchronous batch file annotation for files stored in Cloud Storage."""
    feature = vision_v1.Feature(
        type_=vision_v1.Feature.Type.DOCUMENT_TEXT_DETECTION
    )
    gcs_source = vision_v1.GcsSource(
        uri="gs://cloud-samples-data/vision/pdf_tiff/census2010.pdf"
    )
    input_config = vision_v1.InputConfig(
        gcs_source=gcs_source,
        mime_type="application/pdf",
    )
    gcs_destination = vision_v1.GcsDestination(
        uri=f"gs://{bucket_name}/vision_output/"
    )
    output_config = vision_v1.OutputConfig(
        gcs_destination=gcs_destination,
        batch_size=20,
    )
    async_request = vision_v1.AsyncAnnotateFileRequest(
        features=[feature],
        input_config=input_config,
        output_config=output_config,
    )
    requests = [async_request]

    try:
        operation = client.async_batch_annotate_files(requests=requests)
        print("Waiting for operation to complete...")
        response = operation.result(timeout=420)

        for file_response in response.responses:
            print(
                f"Output destination: {file_response.output_config.gcs_destination.uri}"
            )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to async batch annotate files for bucket {bucket_name}: {e}",
            file=sys.stderr,
        )
        raise


# [END vision_v1_imageannotator_async_batch_annotate_files]