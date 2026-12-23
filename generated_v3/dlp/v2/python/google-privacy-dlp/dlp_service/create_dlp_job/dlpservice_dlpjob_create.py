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

# [START dlp_v2_dlpservice_dlpjob_create]
import sys

import google.api_core.exceptions
from google.cloud import dlp_v2

client = dlp_v2.DlpServiceClient()


def create_dlp_job(project_id: str, job_id: str, bucket_name: str) -> None:
    """Create a Cloud DLP job to inspect Cloud Storage data.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        job_id: Optional caller-chosen ID to identify the DLP job. If empty, the service generates a unique identifier.
        bucket_name: The Cloud Storage bucket name containing the file to inspect.
    """
    parent = f"projects/{project_id}"

    storage_config = dlp_v2.StorageConfig(
        cloud_storage_options=dlp_v2.CloudStorageOptions(
            file_set=dlp_v2.CloudStorageOptions.FileSet(
                url=f"gs://{bucket_name}/example-file.txt"
            )
        )
    )

    inspect_config = dlp_v2.InspectConfig(
        info_types=[
            dlp_v2.InfoType(name="EMAIL_ADDRESS"),
            dlp_v2.InfoType(name="PERSON_NAME"),
        ],
        include_quote=True,
    )

    inspect_job = dlp_v2.InspectJobConfig(
        storage_config=storage_config,
        inspect_config=inspect_config,
    )

    request = dlp_v2.CreateDlpJobRequest(
        parent=parent,
        inspect_job=inspect_job,
        job_id=job_id if job_id else None,
    )

    try:
        response = client.create_dlp_job(request=request)
        print(f"Created DLP job: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"State: {response.state}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create DLP job (project_id={project_id}, job_id={job_id}, bucket_name={bucket_name}): {e}",
            file=sys.stderr,
        )
        raise
# [END dlp_v2_dlpservice_dlpjob_create]