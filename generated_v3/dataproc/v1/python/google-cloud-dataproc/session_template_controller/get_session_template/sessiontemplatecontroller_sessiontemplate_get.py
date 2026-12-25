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

# [START dataproc_v1_sessiontemplatecontroller_sessiontemplate_get]
import sys

import google.api_core.exceptions
from google.cloud import dataproc_v1


def get_session_template(project_id: str, location_id: str, session_template_id: str) -> None:
    """Retrieve a Dataproc session template.

    Args:
        project_id: The ID of the Google Cloud project.
        location_id: The Dataproc region or location where the session template resides.
        session_template_id: The ID of the session template to retrieve.
    """
    api_endpoint = (
        "dataproc.googleapis.com:443"
        if location_id == "global"
        else f"{location_id}-dataproc.googleapis.com:443"
    )
    client = dataproc_v1.SessionTemplateControllerClient(
        client_options={"api_endpoint": api_endpoint}
    )
    name = f"projects/{project_id}/locations/{location_id}/sessionTemplates/{session_template_id}"

    request = dataproc_v1.GetSessionTemplateRequest(name=name)

    try:
        response = client.get_session_template(request=request)
        print(f"Retrieved session template: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get session template project_id={project_id} location_id={location_id} session_template_id={session_template_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END dataproc_v1_sessiontemplatecontroller_sessiontemplate_get]