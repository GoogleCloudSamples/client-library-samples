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

// [START appengine_v1_applications_application_update]

import (
	"context"
	"fmt"
	"io"
	"time"

	appengine "cloud.google.com/go/appengine/apiv1"
	"cloud.google.com/go/appengine/apiv1/appenginepb"
	"google.golang.org/protobuf/types/known/durationpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateApplication updates configuration settings for an App Engine application.
func updateApplication(ctx context.Context, w io.Writer, appID string) error {
	name := fmt.Sprintf("apps/%s", appID)
	application := &appenginepb.Application{
		DefaultCookieExpiration: durationpb.New(24 * time.Hour),
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"default_cookie_expiration"},
	}

	client, err := appengine.NewApplicationsClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ApplicationsClient: %w", err)
	}
	defer client.Close()

	req := &appenginepb.UpdateApplicationRequest{
		Name:        name,
		Application: application,
		UpdateMask:  updateMask,
	}

	op, err := client.UpdateApplication(ctx, req)
	if err != nil {
		return fmt.Errorf("updating application %q: %w", appID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for update on application %q: %w", appID, err)
	}

	fmt.Fprintf(w, "Updated application: %s\n", resp.GetName())
	return nil
}

// [END appengine_v1_applications_application_update]