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

# [START cloudtasks_v2beta2_cloudtasks_upload_queue_yaml]
import sys

from google.api import httpbody_pb2
import google.api_core.exceptions
from google.cloud import tasks_v2beta2

client = tasks_v2beta2.CloudTasksClient()


def upload_queue_yaml(project_id: str) -> None:
    """Uploads a queue configuration to Cloud Tasks using a YAML configuration.

    Args:
        project_id: The Google Cloud project ID against which to upload the queue configuration.
    """
    http_body = httpbody_pb2.HttpBody(
        content_type="application/x-yaml",
        data=b"queue:\n- name: default\n  rate: 5/s\n",
    )

    request = tasks_v2beta2.UploadQueueYamlRequest(
        app_id=project_id,
        http_body=http_body,
    )

    try:
        client.upload_queue_yaml(request=request)
        print(f"Uploaded queue configuration for project: {project_id}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the project exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UploadQueueYaml request failed for project {project_id}: {e}",
            file=sys.stderr,
        )
# [END cloudtasks_v2beta2_cloudtasks_upload_queue_yaml]