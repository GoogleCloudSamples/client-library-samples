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

# [START appengine_v1_services_services_list]
import sys

from google.api_core import exceptions
from google.cloud import appengine_admin_v1


def list_services(project_id: str) -> None:
    """Lists services for an App Engine application.

    Args:
        project_id: The Google Cloud project ID containing the App Engine
            application.
    """
    client = appengine_admin_v1.ServicesClient()

    parent = f"apps/{project_id}"

    request = appengine_admin_v1.ListServicesRequest(
        parent=parent,
    )

    try:
        response = client.list_services(request=request)
        service_count = 0
        for service in response:
            print(f"Service ID: {service.id}")
            print(f"Service Name: {service.name}")
            service_count += 1
        print(f"Total services listed: {service_count}")
    except exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListServices request failed for project {project_id}: {e}",
            file=sys.stderr,
        )
# [END appengine_v1_services_services_list]