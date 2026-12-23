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

# [START dataplex_v1_catalogservice_metadatajob_get]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1

client = dataplex_v1.CatalogServiceClient()


def get_metadata_job(
    location_id: str, metadata_job_id: str, project_id: str
) -> None:
    """Retrieves a metadata job in Dataplex Catalog.

    Args:
        location_id: The Google Cloud region or location where the metadata job
          is located (for example, 'us-central1').
        metadata_job_id: The ID of the metadata job (for example,
          'example-metadata-job').
        project_id: The Google Cloud project ID.
    """
    name = f"projects/{project_id}/locations/{location_id}/metadataJobs/{metadata_job_id}"

    try:
        response = client.get_metadata_job(name=name)
        print(f"Retrieved metadata job: {response.name}")
        print(f"Job state: {response.status.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to retrieve metadata job {metadata_job_id} in location {location_id} for project {project_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dataplex_v1_catalogservice_metadatajob_get]