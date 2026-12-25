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

# [START dlp_v2_dlpservice_finish_dlp_job]
import sys

import google.api_core.exceptions
from google.cloud import dlp_v2

client = dlp_v2.DlpServiceClient()


def finish_dlp_job(project_id: str, location_id: str, dlp_job_id: str) -> None:
    """Finish an active hybrid DLP job.

    Args:
        project_id: The Google Cloud project ID hosting the DLP job.
        location_id: The Google Cloud region or location of the DLP job.
        dlp_job_id: The ID of the DLP job.
    """
    name = f"projects/{project_id}/locations/{location_id}/dlpJobs/{dlp_job_id}"

    try:
        request = dlp_v2.FinishDlpJobRequest(name=name)
        client.finish_dlp_job(request=request)
        print(f"Successfully finished DLP job: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: FinishDlpJob request failed for DLP job {dlp_job_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )


# [END dlp_v2_dlpservice_finish_dlp_job]