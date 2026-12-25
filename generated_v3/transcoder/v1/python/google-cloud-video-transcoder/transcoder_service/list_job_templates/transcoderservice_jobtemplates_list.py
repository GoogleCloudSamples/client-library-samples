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

# [START transcoder_v1_transcoderservice_jobtemplates_list]
import sys

import google.api_core.exceptions
from google.cloud.video import transcoder_v1

client = transcoder_v1.TranscoderServiceClient()


def list_job_templates(project_id: str, location_id: str) -> None:
    """Lists job templates in a specified location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the job templates are located, such as 'us-central1'.
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    try:
        response = client.list_job_templates(parent=parent)
        for job_template in response:
            print(f"Job template: {job_template.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the parent resource exists and the IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListJobTemplates request failed for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END transcoder_v1_transcoderservice_jobtemplates_list]