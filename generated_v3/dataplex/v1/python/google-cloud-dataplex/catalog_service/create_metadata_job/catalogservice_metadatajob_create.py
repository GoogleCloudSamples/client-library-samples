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

# [START dataplex_v1_catalogservice_metadatajob_create]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1


def create_metadata_job(
    location_id: str,
    metadata_job_id: str,
    project_id: str,
    bucket_name: str,
) -> None:
    """Creates a metadata job in Dataplex Catalog and waits for completion.

    Args:
        location_id: The Google Cloud region where the metadata job runs (for example, 'us-central1').
        metadata_job_id: Unique client-assigned identifier for the metadata job.
        project_id: The Google Cloud project ID.
        bucket_name: The Cloud Storage bucket name for exported metadata.
    """
    client = dataplex_v1.CatalogServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}"

    export_spec = dataplex_v1.MetadataJob.ExportJobSpec(
        output_path=f"gs://{bucket_name}/export/",
        scope={"projects": [f"projects/{project_id}"]},
    )
    metadata_job = dataplex_v1.MetadataJob(
        type_=dataplex_v1.MetadataJob.Type.EXPORT,
        export_spec=export_spec,
    )

    try:
        operation = client.create_metadata_job(
            parent=parent,
            metadata_job_id=metadata_job_id,
            metadata_job=metadata_job,
        )
        response = operation.result()
        print(f"Created metadata job: {response.name}")
        print(f"Creation date: {response.create_time}")
        print(f"Status: {response.status.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to create metadata job (project_id={project_id}, "
            f"location_id={location_id}, metadata_job_id={metadata_job_id}, "
            f"bucket_name={bucket_name}): {exc}",
            file=sys.stderr,
        )
        raise
# [END dataplex_v1_catalogservice_metadatajob_create]