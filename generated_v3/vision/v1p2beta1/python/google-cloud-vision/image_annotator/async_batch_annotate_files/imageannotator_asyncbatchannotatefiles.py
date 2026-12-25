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

# [START vision_v1p2beta1_imageannotator_async_batch_annotate_files]
import sys

import google.api_core.exceptions
import google.api_core.operation
from google.cloud import vision_v1, vision_v1p2beta1

client = vision_v1p2beta1.ImageAnnotatorClient()


def async_batch_annotate_files(bucket_name: str) -> None:
    """Asynchronously batch annotate files stored in Cloud Storage."""
    feature = vision_v1p2beta1.Feature(
        type_=vision_v1p2beta1.Feature.Type.DOCUMENT_TEXT_DETECTION
    )
    gcs_source = vision_v1p2beta1.GcsSource(
        uri="gs://cloud-samples-data/vision/pdf_tiff/census2010.pdf"
    )
    input_config = vision_v1p2beta1.InputConfig(
        gcs_source=gcs_source,
        mime_type="application/pdf",
    )
    gcs_destination = vision_v1p2beta1.GcsDestination(
        uri=f"gs://{bucket_name}/output/"
    )
    output_config = vision_v1p2beta1.OutputConfig(
        gcs_destination=gcs_destination,
        batch_size=20,
    )
    request = vision_v1p2beta1.AsyncAnnotateFileRequest(
        features=[feature],
        input_config=input_config,
        output_config=output_config,
    )

    requests = [request]

    try:
        operation = client.async_batch_annotate_files(requests=requests)
        # Vision v1p2beta1 returns a v1 AsyncBatchAnnotateFilesResponse in the LRO Any payload.
        v1_operation = google.api_core.operation.from_gapic(
            operation.operation,
            client.transport.operations_client,
            vision_v1.AsyncBatchAnnotateFilesResponse,
        )
        print("Waiting for operation to complete...")
        response = v1_operation.result(timeout=420)
        print(f"Operation completed: {response}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: AsyncBatchAnnotateFiles failed for bucket_name={bucket_name}: {error}",
            file=sys.stderr,
        )
        raise


# [END vision_v1p2beta1_imageannotator_async_batch_annotate_files]