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

# [START translate_v3_translationservice_import_adaptive_mt_file]
import sys

import google.api_core.exceptions
from google.cloud import translate_v3

client = translate_v3.TranslationServiceClient()


def import_adaptive_mt_file(
    project_id: str, location_id: str, adaptive_mt_dataset_id: str
) -> None:
    """Imports a file into an Adaptive MT dataset.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Adaptive MT dataset is
          located (for example, 'us-central1').
        adaptive_mt_dataset_id: The ID of the Adaptive MT dataset (for example,
          'example_dataset').
    """
    parent = f"projects/{project_id}/locations/{location_id}/adaptiveMtDatasets/{adaptive_mt_dataset_id}"
    file_input_source = translate_v3.FileInputSource(
        content=b"Hello\tHola\nGoodbye\tAdios\n",
        mime_type="text/tab-separated-values",
        display_name="example_source.tsv",
    )

    request = translate_v3.ImportAdaptiveMtFileRequest(
        parent=parent,
        file_input_source=file_input_source,
    )

    try:
        response = client.import_adaptive_mt_file(request=request)
        print(f"Imported file name: {response.adaptive_mt_file.name}")
        print(f"Display name: {response.adaptive_mt_file.display_name}")
        print(f"Entry count: {response.adaptive_mt_file.entry_count}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to import Adaptive MT file for project_id={project_id}, "
            f"location_id={location_id}, adaptive_mt_dataset_id={adaptive_mt_dataset_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END translate_v3_translationservice_import_adaptive_mt_file]