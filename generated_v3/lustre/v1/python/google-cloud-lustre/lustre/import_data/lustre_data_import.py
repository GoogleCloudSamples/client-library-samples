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

# [START lustre_v1_lustre_import_data]
import sys

import google.api_core.exceptions
from google.cloud import lustre_v1

client = lustre_v1.LustreClient(transport="rest")


def import_data(
    project_id: str,
    location_id: str,
    instance_id: str,
    bucket_name: str,
) -> None:
    """Import data from Cloud Storage into a Managed Lustre instance.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud zone where the instance is located (for example, 'us-central1-a').
        instance_id: The ID of the existing Managed Lustre instance.
        bucket_name: The name of the Cloud Storage bucket containing the data to import.
    """
    name = f"projects/{project_id}/locations/{location_id}/instances/{instance_id}"
    gcs_path = lustre_v1.GcsPath(uri=f"gs://{bucket_name}/data/")

    request = lustre_v1.ImportDataRequest(
        name=name,
        gcs_path=gcs_path,
    )

    try:
        # ImportData initiates a long-running operation.
        operation = client.import_data(request=request)
        operation.result()
        print(f"Data import completed for instance: {instance_id}")
        print(f"Source URI: {gcs_path.uri}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: import_data failed for project_id={project_id} "
            f"location_id={location_id} instance_id={instance_id} "
            f"bucket_name={bucket_name}: {e}",
            file=sys.stderr,
        )
        raise
# [END lustre_v1_lustre_import_data]