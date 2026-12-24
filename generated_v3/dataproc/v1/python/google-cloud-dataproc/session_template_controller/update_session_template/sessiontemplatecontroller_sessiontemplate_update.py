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

# [START dataproc_v1_sessiontemplatecontroller_sessiontemplate_update]
import sys

import google.api_core.exceptions
from google.cloud import dataproc_v1

client = dataproc_v1.SessionTemplateControllerClient()


def update_session_template(
    project_id: str, location_id: str, session_template_id: str
) -> None:
    """Updates an existing Dataproc session template.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Dataproc region.
        session_template_id: The ID of the session template to update.
    """
    client = dataproc_v1.SessionTemplateControllerClient(
        client_options={"api_endpoint": f"{location_id}-dataproc.googleapis.com:443"}
    )

    template_name = (
        f"projects/{project_id}/locations/{location_id}/sessionTemplates/"
        f"{session_template_id}"
    )

    try:
        session_template = client.get_session_template(name=template_name)
        session_template.description = "Updated description"
        session_template.name = template_name

        response = client.update_session_template(session_template=session_template)
        print(f"Updated session template: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the session template exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateSessionTemplate failed for session template "
            f"{session_template_id} in project {project_id} and location "
            f"{location_id}: {e}",
            file=sys.stderr,
        )
# [END dataproc_v1_sessiontemplatecontroller_sessiontemplate_update]