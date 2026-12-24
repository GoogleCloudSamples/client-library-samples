// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START discoveryengine_v1_projectservice_provision_project]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1/discoveryenginepb"
)

// provisionProject provisions a project for Discovery Engine.
func provisionProject(ctx context.Context, w io.Writer, projectID string) error {
	dataUseTermsVersion := "2022-11-23"
	acceptDataUseTerms := true
	name := fmt.Sprintf("projects/%s", projectID)

	client, err := discoveryengine.NewProjectClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ProjectClient: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.ProvisionProjectRequest{
		Name:                name,
		AcceptDataUseTerms:  acceptDataUseTerms,
		DataUseTermsVersion: dataUseTermsVersion,
	}

	op, err := client.ProvisionProject(ctx, req)
	if err != nil {
		return fmt.Errorf("provisioning project %q: %w", projectID, err)
	}

	project, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for project %q provisioning: %w", projectID, err)
	}

	fmt.Fprintf(w, "Provisioned project: %s\n", project.GetName())

	return nil
}

// [END discoveryengine_v1_projectservice_provision_project]