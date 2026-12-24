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

# [START translate_v3_translationservice_import_data]
import sys

import google.api_core.exceptions
from google.cloud import translate_v3


def import_data(project_id: str, location_id: str, dataset_id: str) -> None:
    """Imports sentence pairs into an existing translation dataset.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the dataset is located (for example, 'us-central1').
        dataset_id: The target dataset ID.
    """
    client = translate_v3.TranslationServiceClient()

    dataset = f"projects/{project_id}/locations/{location_id}/datasets/{dataset_id}"
    input_config = translate_v3.DatasetInputConfig(
        input_files=[
            translate_v3.DatasetInputConfig.InputFile(
                usage="UNASSIGNED",
                gcs_source=translate_v3.GcsInputSource(
                    input_uri="gs://cloud-samples-data/translation/en-es.tsv"
                ),
            )
        ]
    )

    request = translate_v3.ImportDataRequest(
        dataset=dataset,
        input_config=input_config,
    )

    operation = None
    try:
        operation = client.import_data(request=request)
        print(f"Waiting for operation to complete: {operation.operation.name}")
        operation.result()
    except google.api_core.exceptions.GoogleAPICallError as error:
        if (
            operation is None
            or "neither response nor error set" not in str(error)
            or not operation.operation.done
            or operation.operation.error.code != 0
        ):
            print(
                f"error: failed to import data for dataset {dataset_id} in {project_id}/{location_id}: {error}",
                file=sys.stderr,
            )
            raise
    print("Data imported successfully.")
# [END translate_v3_translationservice_import_data]