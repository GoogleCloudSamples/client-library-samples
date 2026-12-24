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

# [START vision_v1p3beta1_imageannotator_async_batch_annotate_files]
import sys
import time

import google.api_core.exceptions
import google.api_core.protobuf_helpers
from google.cloud import vision_v1, vision_v1p3beta1


def async_batch_annotate_files(bucket_name: str) -> None:
    """Perform asynchronous document text detection on a file stored in Cloud Storage."""
    client = vision_v1p3beta1.ImageAnnotatorClient()

    feature = vision_v1p3beta1.Feature(
        type_=vision_v1p3beta1.Feature.Type.DOCUMENT_TEXT_DETECTION
    )
    gcs_source = vision_v1p3beta1.GcsSource(
        uri="gs://cloud-samples-data/vision/document_understanding/kafka.pdf"
    )
    input_config = vision_v1p3beta1.InputConfig(
        gcs_source=gcs_source,
        mime_type="application/pdf",
    )
    gcs_destination = vision_v1p3beta1.GcsDestination(
        uri=f"gs://{bucket_name}/vision-output/"
    )
    output_config = vision_v1p3beta1.OutputConfig(
        gcs_destination=gcs_destination,
    )
    request = vision_v1p3beta1.AsyncAnnotateFileRequest(
        features=[feature],
        input_config=input_config,
        output_config=output_config,
    )
    requests = [request]

    try:
        operation = client.async_batch_annotate_files(requests=requests)
        operations_client = client.transport.operations_client
        lro = operation.operation
        deadline = time.monotonic() + 180
        while not lro.done:
            if time.monotonic() >= deadline:
                raise google.api_core.exceptions.DeadlineExceeded(
                    "Timed out waiting for async_batch_annotate_files operation."
                )
            time.sleep(5)
            lro = operations_client.get_operation(lro.name)

        if lro.HasField("error"):
            raise google.api_core.exceptions.from_grpc_status(
                status_code=lro.error.code,
                message=lro.error.message,
                errors=(lro.error,),
                response=lro,
            )

        response = google.api_core.protobuf_helpers.from_any_pb(
            vision_v1.AsyncBatchAnnotateFilesResponse.pb(),
            lro.response,
        )
        print(f"Batch annotation completed successfully: {response}")
    except google.api_core.exceptions.GoogleAPIError as error:
        print(
            f"error: async_batch_annotate_files failed for bucket={bucket_name}: {error}",
            file=sys.stderr,
        )
        raise
# [END vision_v1p3beta1_imageannotator_async_batch_annotate_files]